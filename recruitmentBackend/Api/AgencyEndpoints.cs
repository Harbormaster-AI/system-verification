
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class AgencyEndpoints
{
    public static IEndpointRouteBuilder MapAgencyEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/agency").WithTags("Agencys");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);


        group.MapPut("/addToRecruiters", AddToRecruiters);
        group.MapPut("/removeFromRecruiters", RemoveFromRecruiters);

        group.MapPut("/addToVendorAgreements", AddToVendorAgreements);
        group.MapPut("/removeFromVendorAgreements", RemoveFromVendorAgreements);

        group.MapPut("/addToBackgroundChecks", AddToBackgroundChecks);
        group.MapPut("/removeFromBackgroundChecks", RemoveFromBackgroundChecks);


        return app;
    }

    private static async Task<IResult> Create(
        AgencyRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAgency(request);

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
        AgencyRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAgency(request);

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
        IAgencyService service,
        CancellationToken cancellationToken)
    {

        var agency = await service.Get(identifier, cancellationToken);
        return agency is null ? Results.NotFound() : Results.Ok(agency);
    }


    private static async Task<IResult> GetAll(
        IAgencyService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(AgencyResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToRecruiters(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToRecruiters(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromRecruiters(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromRecruiters(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToVendorAgreements(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToVendorAgreements(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromVendorAgreements(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromVendorAgreements(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToBackgroundChecks(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToBackgroundChecks(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromBackgroundChecks(
        MultipleAssociationRequest request,
        IAgencyService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromBackgroundChecks(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Agency mapRequestToAgency(AgencyRequest request)
    {
        var model = new Agency
        {
            Id = request.Id,
            Name = request.Name,
            Website = request.Website,
            AgencyType = request.AgencyType,
        };
        return model;
    }

}
