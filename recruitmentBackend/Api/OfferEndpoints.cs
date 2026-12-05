
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class OfferEndpoints
{
    public static IEndpointRouteBuilder MapOfferEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/offer").WithTags("Offers");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignApplication", AssignApplication);
        group.MapPut("/unassignApplication", UnassignApplication);

        group.MapPut("/addToApprovals", AddToApprovals);
        group.MapPut("/removeFromApprovals", RemoveFromApprovals);


        return app;
    }

    private static async Task<IResult> Create(
        OfferRequest request,
        IOfferService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOffer(request);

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
        OfferRequest request,
        IOfferService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOffer(request);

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
        IOfferService service,
        CancellationToken cancellationToken)
    {

        var offer = await service.Get(identifier, cancellationToken);
        return offer is null ? Results.NotFound() : Results.Ok(offer);
    }


    private static async Task<IResult> GetAll(
        IOfferService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(OfferResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IOfferService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignApplication(
        AssociationRequest request,
        IOfferService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignApplication(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignApplication(
    AssociationRequest request,
    IOfferService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignApplication(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToApprovals(
        MultipleAssociationRequest request,
        IOfferService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToApprovals(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromApprovals(
        MultipleAssociationRequest request,
        IOfferService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromApprovals(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Offer mapRequestToOffer(OfferRequest request)
    {
        var model = new Offer
        {
            Id = request.Id,
            OfferNumber = request.OfferNumber,
            BaseSalary = request.BaseSalary,
            BonusTarget = request.BonusTarget,
            EquityGrant = request.EquityGrant,
            StartDate = request.StartDate,
            ExpirationDate = request.ExpirationDate,
            Status = request.Status,
            ContractType = request.ContractType,
        };
        return model;
    }

}
