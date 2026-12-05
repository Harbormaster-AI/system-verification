
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class ReferralEndpoints
{
    public static IEndpointRouteBuilder MapReferralEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/referral").WithTags("Referrals");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignCandidate", AssignCandidate);
        group.MapPut("/unassignCandidate", UnassignCandidate);
        group.MapPut("/assignReferrerEmployee", AssignReferrerEmployee);
        group.MapPut("/unassignReferrerEmployee", UnassignReferrerEmployee);
        group.MapPut("/assignReferrerAgencyRecruiter", AssignReferrerAgencyRecruiter);
        group.MapPut("/unassignReferrerAgencyRecruiter", UnassignReferrerAgencyRecruiter);


        return app;
    }

    private static async Task<IResult> Create(
        ReferralRequest request,
        IReferralService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToReferral(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        ReferralRequest request,
        IReferralService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToReferral(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IReferralService service,
        CancellationToken cancellationToken)
    {

        var referral = await service.Get(identifier, cancellationToken);
        return referral is null ? Results.NotFound() : Results.Ok(referral);
    }


    private static async Task<IResult> GetAll(
        IReferralService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(ReferralResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IReferralService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignCandidate(
        AssociationRequest request,
        IReferralService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignCandidate(
    AssociationRequest request,
    IReferralService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignReferrerEmployee(
        AssociationRequest request,
        IReferralService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignReferrerEmployee(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignReferrerEmployee(
    AssociationRequest request,
    IReferralService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignReferrerEmployee(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignReferrerAgencyRecruiter(
        AssociationRequest request,
        IReferralService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignReferrerAgencyRecruiter(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignReferrerAgencyRecruiter(
    AssociationRequest request,
    IReferralService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignReferrerAgencyRecruiter(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static Referral mapRequestToReferral(ReferralRequest request)
    {
        var model = new Referral
        {
            Id = request.Id,
            ReferralCode = request.ReferralCode,
            Relationship = request.Relationship,
            BonusEligible = request.BonusEligible,
        };
        return model;
    }

}
