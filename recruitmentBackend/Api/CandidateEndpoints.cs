
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class CandidateEndpoints
{
    public static IEndpointRouteBuilder MapCandidateEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/candidate").WithTags("Candidates");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);


        group.MapPut("/addToApplications", AddToApplications);
        group.MapPut("/removeFromApplications", RemoveFromApplications);

        group.MapPut("/addToResumes", AddToResumes);
        group.MapPut("/removeFromResumes", RemoveFromResumes);

        group.MapPut("/addToReferrals", AddToReferrals);
        group.MapPut("/removeFromReferrals", RemoveFromReferrals);

        group.MapPut("/addToCommunications", AddToCommunications);
        group.MapPut("/removeFromCommunications", RemoveFromCommunications);


        return app;
    }

    private static async Task<IResult> Create(
        CandidateRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToCandidate(request);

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
        CandidateRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToCandidate(request);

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
        ICandidateService service,
        CancellationToken cancellationToken)
    {

        var candidate = await service.Get(identifier, cancellationToken);
        return candidate is null ? Results.NotFound() : Results.Ok(candidate);
    }


    private static async Task<IResult> GetAll(
        ICandidateService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(CandidateResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToApplications(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToApplications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromApplications(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromApplications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToResumes(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToResumes(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromResumes(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromResumes(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToReferrals(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToReferrals(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromReferrals(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromReferrals(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToCommunications(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToCommunications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromCommunications(
        MultipleAssociationRequest request,
        ICandidateService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromCommunications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Candidate mapRequestToCandidate(CandidateRequest request)
    {
        var model = new Candidate
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
            Location = request.Location,
            Linkedin = request.Linkedin,
            WorkAuthorization = request.WorkAuthorization,
            RelocationPreference = request.RelocationPreference,
        };
        return model;
    }

}
